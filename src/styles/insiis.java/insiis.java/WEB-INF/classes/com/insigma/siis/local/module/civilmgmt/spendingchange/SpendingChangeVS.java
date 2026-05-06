/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.spendingchange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Mz_dy;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Mz_dyjl;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.oldinforeg.OldInfoRegBS;
/*     */ import com.insigma.siis.local.business.civilmgmt.spendingchange.SpendingChangeBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.InfoRegFormDTO;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SpendingChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public boolean clickFlag = false;
/*     */   
/*     */   public AlterInfoDTO checkPerson(String aac001) throws AppException {
/*  50 */     return (new SpendingChangeBS()).checkPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/*  60 */     return (new OldInfoRegBS()).changeHkc009(hkc009);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(InfoRegFormDTO infodto) throws AppException {
/*  72 */     if (!this.clickFlag) {
/*  73 */       this.clickFlag = true;
/*     */     } else {
/*  75 */       throw new AppException("璇峰嬁閲嶅鐐瑰嚮淇濆瓨鎸夐挳");
/*     */     } 
/*     */     
/*  78 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/*  79 */     JSONArray jList = JSONArray.fromObject(infodto.getHkc2Data());
/*  80 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00022", "2");
/*  81 */     for (int i = 0; i < jList.size(); i++) {
/*  82 */       JSONObject jObj = jList.getJSONObject(i);
/*  83 */       HKC2DTO dto = new HKC2DTO();
/*  84 */       dto.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/*  85 */       dto.setHkc023(jObj.getString("hkc023"));
/*  86 */       dto.setAae044(jObj.getString("aae044"));
/*  87 */       dto.setEac149(jObj.getString("eac149"));
/*  88 */       dto.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/*  89 */       dto.setHkc025(jObj.getString("hkc025"));
/*  90 */       dto.setHkc026(jObj.getString("hkc026"));
/*  91 */       dto.setHkc027(jObj.getString("hkc027"));
/*  92 */       dto.setHkc028(jObj.getString("hkc028"));
/*  93 */       dto.setHkc029(jObj.getString("hkc029"));
/*  94 */       dto.setHkc030(jObj.getString("hkc030"));
/*  95 */       dto.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/*  96 */       dto.setHkc032(jObj.getString("hkc032"));
/*  97 */       dto.setHkc033(jObj.getString("hkc033"));
/*  98 */       dto.setHkc034(jObj.getString("hkc034"));
/*  99 */       dto.setHkc072(jObj.getString("aae144"));
/* 100 */       dto.setHkc073(jObj.getString("hkc073"));
/* 101 */       dto.setHkc167(jObj.getString("hkc167"));
/* 102 */       dto.setHkc168(jObj.getString("hkc168"));
/* 103 */       dto.setAac011(jObj.getString("aac011"));
/* 104 */       if (jObj.getString("hkc306") != null && jObj.getString("hkc306").length() > 10) {
/* 105 */         dto.setHkc306(jObj.getString("hkc306").substring(0, 10));
/*     */       } else {
/* 107 */         dto.setHkc306(jObj.getString("hkc306"));
/*     */       } 
/* 109 */       dto.setHkc305(jObj.getString("hkc305"));
/* 110 */       items.add(dto);
/*     */     } 
/* 112 */     infodto.setAaz002(aaz002);
/*     */     
/* 114 */     infodto.setHkc037((new CivilUtil()).takeUserArea());
/* 115 */     SpendingChangeBS bs = new SpendingChangeBS();
/* 116 */     bs.setItems(items);
/* 117 */     bs.save(infodto);
/* 118 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void daiyu(String aac001, String hkc001) throws AppException {
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     Date currentTime = new Date();
/* 125 */     SimpleDateFormat formatter = new SimpleDateFormat("yyyyMM");
/* 126 */     String dateString = formatter.format(currentTime);
/* 127 */     Mz_dy mz_dy = (Mz_dy)sess.createQuery("from  Mz_dy where hkc001=" + hkc001 + " and aac001=" + aac001).uniqueResult();
/* 128 */     if (mz_dy != null) {
/* 129 */       mz_dy.setEae070(Long.valueOf(Long.parseLong(dateString)));
/* 130 */       sess.update(mz_dy);
/*     */     } else {
/* 132 */       Mz_dy mz = new Mz_dy();
/* 133 */       mz.setEae070(Long.valueOf(Long.parseLong(dateString)));
/*     */       
/* 135 */       mz.setAac001(Long.valueOf(Long.parseLong(aac001)));
/* 136 */       mz.setHkc001(Long.valueOf(Long.parseLong(hkc001)));
/* 137 */       sess.save(mz);
/*     */     } 
/* 139 */     Mz_dyjl mz1 = new Mz_dyjl();
/*     */     
/* 141 */     mz1.setEae070(Long.valueOf(Long.parseLong(dateString)));
/* 142 */     mz1.setAae100("1");
/* 143 */     mz1.setAac001(Long.valueOf(Long.parseLong(aac001)));
/* 144 */     mz1.setHkc001(Long.valueOf(Long.parseLong(hkc001)));
/* 145 */     sess.save(mz1);
/* 146 */     sess.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\spendingchange\SpendingChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
