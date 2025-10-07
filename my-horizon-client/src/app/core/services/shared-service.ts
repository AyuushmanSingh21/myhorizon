import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class SharedService {

  // private dataSource = new BehaviorSubject<any>(null);
  private key: CryptoKey | null = null;
  // editCenterData = this.dataSource.asObservable();
  // editOrganisationData = this.dataSource.asObservable();

  // centerEditData(data: any) {
  //   this.dataSource.next(data);
  // }

  // organisationEditData(data: any) {
  //   this.dataSource.next(data);
  // }

  // Generate AES-GCM key
  async generateKey(): Promise<void> {
    this.key = await crypto.subtle.generateKey(
      { name: 'AES-GCM', length: 256 },
      true,
      ['encrypt', 'decrypt']
    );
  }

  // Encrypt text (password)
  async encrypt(text: string): Promise<{ cipher: string; iv: string }> {
    if (!this.key) {
      await this.generateKey();
    }

    const iv = crypto.getRandomValues(new Uint8Array(12));
    const encoded = new TextEncoder().encode(text);

    const encryptedBuffer = await crypto.subtle.encrypt(
      { name: 'AES-GCM', iv },
      this.key!,
      encoded
    );

    // Convert to Base64 for transmission
    const cipher = btoa(String.fromCharCode(...new Uint8Array(encryptedBuffer)));
    const ivBase64 = btoa(String.fromCharCode(...iv));

    return { cipher, iv: ivBase64 };
  }

  // Decrypt text (optional, if needed)
  async decrypt(cipher: string, ivBase64: string): Promise<string> {
    if (!this.key) {
      throw new Error('Key not initialized');
    }

    const encryptedBytes = Uint8Array.from(atob(cipher), c => c.charCodeAt(0));
    const iv = Uint8Array.from(atob(ivBase64), c => c.charCodeAt(0));

    const decryptedBuffer = await crypto.subtle.decrypt(
      { name: 'AES-GCM', iv },
      this.key!,
      encryptedBytes
    );

    return new TextDecoder().decode(decryptedBuffer);
  }

}
