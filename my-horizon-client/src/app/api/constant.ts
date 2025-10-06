export class Constants {
    public static get POSTAL_CODE_API(): string { return 'https://api.postalpincode.in/pincode/'; }
    public static get GET_ALL_SKILLS(): string { return '/skills/'; }
    public static get TOKEN(): string { return '/oauth/token'; }
    public static get GET_ALL_CENTERS(): string { return '/api/mdm/centers'; }
    public static get ADD_CENTER(): string { return '/api/mdm/center'; }
    public static get EDIT_CENTER(): string { return '/api/mdm/center'; }
    public static get GET_CENTER_BY_ID(): string { return '/api/mdm/center'; }
    // public static get GET_ALL_SKILLS(): string { return '/api/mdm/skills'; }
    public static get ADD_SKILL(): string { return '/api/mdm/skill'; }
    public static get EDIT_SKILL(): string { return '/api/mdm/skill'; }
    public static get GET_SKILL_BY_ID(): string { return '/api/mdm/skill'; }
    public static get GET_ALL_ORGANISATIONS(): string { return '/api/mdm/organizations'; }
    public static get ADD_ORGANISATION(): string { return '/api/mdm/organization'; }
    public static get EDIT_ORGANISATION(): string { return '/api/mdm/organization'; }
    public static get GET_ORGANISATION_BY_ID(): string { return '/api/mdm/organization'; }
}