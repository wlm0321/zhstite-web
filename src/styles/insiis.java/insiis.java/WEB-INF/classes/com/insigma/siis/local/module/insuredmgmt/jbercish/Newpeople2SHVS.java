/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.jbercish;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.NewPeopleJBBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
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
/*     */ public class Newpeople2SHVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<FindJBPeopleDTO> queryJBMaster(FindJBPeopleDTO qemDTO) throws AppException {
/*  27 */     NewPeopleJBBS bs = new NewPeopleJBBS();
/*  28 */     return bs.queryJBMaster(qemDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(FindJBPeopleDTO qemDTO) throws AppException {
/*  37 */     NewPeopleJBBS bs = new NewPeopleJBBS();
/*     */     
/*  39 */     if (qemDTO.getflag().equals("1")) {
/*  40 */       bs.audit(qemDTO);
/*     */     }
/*  42 */     if (qemDTO.getflag().equals("2")) {
/*  43 */       bs.update(qemDTO);
/*     */     }
/*     */     
/*  46 */     JSONArray jList = JSONArray.fromObject(qemDTO.getgrid1Data());
/*     */     
/*  48 */     for (int i = 0; i < jList.size(); i++) {
/*  49 */       JSONObject jObj = jList.getJSONObject(i);
/*  50 */       boolean checked = jObj.getBoolean("check");
/*  51 */       Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/*     */       
/*  53 */       (new QmcbService()).Qmcb_6030((String)aac001, Long.valueOf(0L));
/*  54 */       if (checked) {
/*     */         
/*  56 */         YgDTO dto = new YgDTO();
/*  57 */         dto.setAaa121("A3103");
/*  58 */         dto.setAac001(aac001.toString());
/*  59 */         dto.setFunctionid("A3103");
/*  60 */         dto.setSyncStatus("I");
/*  61 */         dto.setSystemid("003");
/*  62 */         dto.setFromdata("0");
/*  63 */         dto.setEae024("0");
/*     */         
/*  65 */         YgBS ygbs = new YgBS();
/*     */         try {
/*  67 */           ygbs.banli(dto);
/*  68 */         } catch (Exception e) {
/*     */           
/*  70 */           e.printStackTrace();
/*     */         } 
/*     */         
/*     */         try {
/*  74 */           Thread.sleep(2000L);
/*  75 */         } catch (InterruptedException e1) {
/*     */           
/*  77 */           e1.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/*  81 */         YgDTO dto2 = new YgDTO();
/*  82 */         dto2.setAaa121("A3104");
/*  83 */         dto2.setAac001(aac001.toString());
/*  84 */         dto2.setFunctionid("A3104");
/*  85 */         dto2.setSyncStatus("I");
/*  86 */         dto2.setSystemid("003");
/*  87 */         dto2.setFromdata("0");
/*  88 */         dto2.setEae024("0");
/*     */         
/*  90 */         YgBS ygbs2 = new YgBS();
/*     */         try {
/*  92 */           ygbs2.banjie(dto2);
/*  93 */         } catch (Exception e) {
/*     */           
/*  95 */           e.printStackTrace();
/*     */         } 
/*     */         
/*     */         try {
/*  99 */           Thread.sleep(2000L);
/* 100 */         } catch (InterruptedException e1) {
/*     */           
/* 102 */           e1.printStackTrace();
/*     */         } 
/*     */ 
/*     */         
/* 106 */         YgDTO dto3 = new YgDTO();
/* 107 */         dto3.setAaa121("A3105");
/* 108 */         dto3.setAac001(aac001.toString());
/* 109 */         dto3.setFunctionid("A3105");
/* 110 */         dto3.setSyncStatus("I");
/* 111 */         dto3.setSystemid("003");
/* 112 */         dto3.setFromdata("0");
/* 113 */         dto3.setEae024("0");
/*     */         
/* 115 */         YgBS ygbs3 = new YgBS();
/*     */         try {
/* 117 */           ygbs3.songda(dto3);
/* 118 */         } catch (Exception e) {
/*     */           
/* 120 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\jbercish\Newpeople2SHVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
