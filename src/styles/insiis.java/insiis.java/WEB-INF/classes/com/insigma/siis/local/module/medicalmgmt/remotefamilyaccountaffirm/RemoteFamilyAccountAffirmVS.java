/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.remotefamilyaccountaffirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.remotefamilyaccountaffirm.RemoteFamilyAccountAffirmBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.remotefamilyaccountaffirm.entity.Kd02;
/*     */ import com.insigma.siis.local.module.medicalmgmt.remotefamilyaccountaffirm.RemoteFamilyAccountAffirmDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RemoteFamilyAccountAffirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RemoteFamilyAccountAffirmDTO queryBoundInfo(String aae135, String aac003, String aae100) throws AppException {
/*  22 */     RemoteFamilyAccountAffirmBS bs = new RemoteFamilyAccountAffirmBS();
/*  23 */     return bs.queryBoundInfo(aae135, aac003, aae100);
/*     */   }
/*     */   
/*     */   public RemoteFamilyAccountAffirmDTO queryBoundInfo1(String aae135, String aac003, String aae100, String aae016) throws AppException {
/*  27 */     RemoteFamilyAccountAffirmBS bs = new RemoteFamilyAccountAffirmBS();
/*  28 */     return bs.queryBoundInfo1(aae135, aac003, aae100, aae016);
/*     */   }
/*     */   
/*     */   public RemoteFamilyAccountAffirmDTO queryBoundInfo1verify(String aae135, String aac003) throws AppException {
/*  32 */     RemoteFamilyAccountAffirmBS bs = new RemoteFamilyAccountAffirmBS();
/*  33 */     return bs.queryBoundInfo1verify(aae135, aac003);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac01 checkBoundPeople(String aae135, String aac003, Long aac002) throws AppException {
/*  42 */     RemoteFamilyAccountAffirmBS bs = new RemoteFamilyAccountAffirmBS();
/*  43 */     return bs.checkBoundPeople(aae135, aac003, aac002);
/*     */   }
/*     */   
/*     */   public void save(RemoteFamilyAccountAffirmDTO dto) throws AppException {
/*  47 */     if (dto.getFlag().equals("1")) {
/*  48 */       (new RemoteFamilyAccountAffirmBS()).saveAffirm(dto);
/*  49 */     } else if (dto.getFlag().equals("2")) {
/*  50 */       (new RemoteFamilyAccountAffirmBS()).cancelAffirm(dto);
/*     */     } else {
/*  52 */       (new RemoteFamilyAccountAffirmBS()).updateAffirm(dto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void doaudit(RemoteFamilyAccountAffirmDTO dto) throws Exception {
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     JSONArray jList = JSONArray.fromObject(dto.getGridData());
/*  59 */     if (dto.getAuditFlag().equals("1")) {
/*  60 */       for (int i = 0; i < jList.size(); i++) {
/*  61 */         JSONObject jo = jList.getJSONObject(i);
/*  62 */         if (jo.get("check") != null && !jo.get("check").equals("") && jo.getBoolean("check")) {
/*  63 */           Kd02 kd02 = new Kd02();
/*  64 */           kd02 = (Kd02)sess.load(Kd02.class, 
/*  65 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz220")));
/*     */           
/*  67 */           String eae024 = "0";
/*  68 */           String eae025 = "I";
/*     */           
/*  70 */           if (kd02.getAae016().equals("5")) {
/*  71 */             eae024 = "2";
/*  72 */             eae025 = "D";
/*  73 */             kd02.setAae016("1");
/*  74 */             kd02.setAae100("0");
/*  75 */             kd02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  76 */             kd02.setAae015(HBUtil.getSysdate());
/*  77 */             sess.update(kd02);
/*  78 */           } else if (kd02.getAae016().equals("4")) {
/*  79 */             eae024 = "1";
/*  80 */             eae025 = "U";
/*  81 */             kd02.setAae016("1");
/*  82 */             kd02.setAae100("1");
/*  83 */             kd02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  84 */             kd02.setAae015(HBUtil.getSysdate());
/*  85 */             sess.update(kd02);
/*  86 */             Kd02 kd02_1 = (Kd02)sess.createQuery("from Kd02 where aae016 = '6' and aac002= " + kd02.getAac002()).uniqueResult();
/*  87 */             if (kd02_1 != null) {
/*  88 */               kd02_1.setAae016("1");
/*  89 */               kd02_1.setAae100("0");
/*  90 */               kd02_1.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  91 */               kd02_1.setAae015(HBUtil.getSysdate());
/*  92 */               sess.update(kd02_1);
/*     */             } 
/*     */           } else {
/*  95 */             kd02.setAae100("1");
/*  96 */             kd02.setAae016("1");
/*  97 */             kd02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  98 */             kd02.setAae015(HBUtil.getSysdate());
/*  99 */             sess.update(kd02);
/*     */           } 
/*     */         } 
/*     */       } 
/* 103 */     } else if (dto.getAuditFlag().equals("2")) {
/* 104 */       for (int i = 0; i < jList.size(); i++) {
/* 105 */         JSONObject jo = jList.getJSONObject(i);
/* 106 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 107 */           Kd02 kd02 = new Kd02();
/* 108 */           String eae024 = "0";
/* 109 */           String eae025 = "I";
/* 110 */           kd02 = (Kd02)sess.load(Kd02.class, 
/* 111 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz220")));
/* 112 */           if (kd02.getAae016().equals("5")) {
/* 113 */             eae024 = "2";
/* 114 */             eae025 = "D";
/* 115 */             kd02.setAae016("2");
/* 116 */             kd02.setAae100("1");
/* 117 */             kd02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 118 */             kd02.setAae015(HBUtil.getSysdate());
/* 119 */             sess.update(kd02);
/* 120 */           } else if (kd02.getAae016().equals("4")) {
/* 121 */             eae024 = "1";
/* 122 */             eae025 = "U";
/* 123 */             kd02.setAae016("2");
/* 124 */             kd02.setAae100("0");
/* 125 */             kd02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 126 */             kd02.setAae015(HBUtil.getSysdate());
/* 127 */             sess.update(kd02);
/* 128 */             Kd02 kd02_1 = (Kd02)sess.createQuery("from Kd02 where aae016 = '6' and aac002= " + kd02.getAac002()).uniqueResult();
/* 129 */             if (kd02_1 != null) {
/* 130 */               kd02_1.setAae016("2");
/* 131 */               kd02_1.setAae100("1");
/* 132 */               kd02_1.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 133 */               kd02_1.setAae015(HBUtil.getSysdate());
/* 134 */               sess.update(kd02_1);
/*     */             } 
/*     */           } else {
/* 137 */             kd02.setAae016("2");
/* 138 */             kd02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 139 */             kd02.setAae015(HBUtil.getSysdate());
/* 140 */             sess.update(kd02);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\remotefamilyaccountaffirm\RemoteFamilyAccountAffirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
