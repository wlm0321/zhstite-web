/*     */ package WEB.com.insigma.siis.local.module.shortmessageplatform.businessbatchnotice;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.shortmessageplatform.bs.BusinessBatchNoticeDTO;
/*     */ import com.insigma.siis.local.business.shortmessageplatform.bs.ShortMessageBS;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BusinessBatchNoticeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<BusinessBatchNoticeDTO> checkBatchNotice(String ac01Data) throws AppException {
/*  46 */     JSONArray batchList = JSONArray.fromObject(ac01Data);
/*  47 */     List<BusinessBatchNoticeDTO> list = new ArrayList<BusinessBatchNoticeDTO>();
/*  48 */     ShortMessageBS bs = new ShortMessageBS();
/*  49 */     for (int i = 0; i < batchList.size(); i++) {
/*  50 */       JSONObject jObj = batchList.getJSONObject(i);
/*  51 */       boolean checked = jObj.getBoolean("check");
/*  52 */       BusinessBatchNoticeDTO dto = new BusinessBatchNoticeDTO();
/*  53 */       if (checked) {
/*     */         
/*  55 */         dto.setNum(jObj.getString("num"));
/*  56 */         dto.setAac003(jObj.getString("aac003"));
/*  57 */         dto.setAae135(jObj.getString("aae135"));
/*  58 */         dto.setEac001(jObj.getString("eac001"));
/*  59 */         if (jObj.containsKey("aac156")) {
/*  60 */           String aac156 = jObj.getString("aac156");
/*     */           
/*  62 */           aac156 = aac156.replaceAll(" ", "");
/*  63 */           String flag = bs.phoneNumber(aac156);
/*  64 */           if (flag.equals("1")) {
/*  65 */             dto.setCheck(Boolean.valueOf(true));
/*     */           } else {
/*  67 */             dto.setError(flag);
/*  68 */             dto.setCheck(Boolean.valueOf(false));
/*     */           } 
/*  70 */           dto.setAac156(aac156);
/*     */         } else {
/*     */           
/*  73 */           dto.setCheck(Boolean.valueOf(false));
/*  74 */           dto.setError("鎵嬫満鍙风爜涓嶈兘涓虹┖锛?);
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  80 */       list.add(dto);
/*     */     } 
/*     */     
/*  83 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(BusinessBatchNoticeDTO dto) throws AppException {
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     ShortMessageBS bs = new ShortMessageBS();
/*     */ 
/*     */     
/*  92 */     String ac01data = dto.getAc01Data();
/*  93 */     String blywny = dto.getBlywny().replaceAll(" ", "");
/*  94 */     String year = blywny.substring(0, 4);
/*  95 */     String month = blywny.substring(5, 6);
/*  96 */     List<String> list = new ArrayList<String>();
/*  97 */     if (ac01data != null && !ac01data.equals("")) {
/*  98 */       JSONArray jsonArray = JSONArray.fromObject(ac01data);
/*  99 */       for (int j = 0; j < jsonArray.size(); j++) {
/* 100 */         JSONObject jObj = jsonArray.getJSONObject(j);
/*     */         
/* 102 */         String eac001 = jObj.getString("eac001");
/* 103 */         String aac003 = jObj.getString("aac003");
/* 104 */         String aae135 = jObj.getString("aae135");
/* 105 */         String aac156 = jObj.getString("aac156");
/* 106 */         String content = "鎮ㄥソ" + aac003 + "!,鎮ㄥ凡缁忓埌杈鹃€€浼戝勾榫勶紝璇蜂簬" + year + "骞? + month + "鏈?5鏃ュ埌25鏈熼棿鍒扮ぞ淇?5鎴?6鍙风獥鍙ｅ姙鐞嗛€€浼戞墜缁€?;
/*     */         
/* 108 */         Long aac001 = new Long("0");
/*     */         
/* 110 */         Query query = sess.createQuery("from Ac01 a where a.aae135=:aae135 and a.eac001=:eac001");
/* 111 */         query.setString("aae135", aae135);
/* 112 */         query.setString("eac001", eac001);
/* 113 */         List<Ac01> listAc01 = query.list();
/* 114 */         if (listAc01.size() == 1) {
/* 115 */           Ac01 ac01 = listAc01.get(0);
/* 116 */           aac001 = ac01.getAac001();
/*     */         } 
/*     */ 
/*     */         
/* 120 */         String sql = "insert into smdf(ATTIME,SOURCEADDR,DESTADDR,CONTENT,NEEDSTATEREPORT,SERVICEID,FEETYPE,FEECODE,SMTYPE,MESSAGEID,SENDLEVEL, SMDFID,SBTYPE,REALTIME,AAC001,SENDSTATE)values(sysdate,'106573079933','" + 
/* 121 */           aac156 + "','" + content + "',0,'12345','01','000',0,'0',0,sq_smdfid.nextval@NETREPDB,'06','2'," + aac001 + ",'0')";
/* 122 */         HBUtil.executeUpdate(sql);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\shortmessageplatform\businessbatchnotice\BusinessBatchNoticeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
