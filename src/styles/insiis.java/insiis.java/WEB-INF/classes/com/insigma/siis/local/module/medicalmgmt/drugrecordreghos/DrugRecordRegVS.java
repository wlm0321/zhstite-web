/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.drugrecordreghos;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.DrugRecordRegBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.DrugRecordReghosBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.entity.KC81_KC82;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreghos.DrugRecordRegDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DrugRecordRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public DrugRecordRegDTO checkMsgInfo(Long aac001) throws AppException {
/*  30 */     DrugRecordReghosBS bs = new DrugRecordReghosBS();
/*  31 */     return bs.isTheBody(aac001);
/*     */   }
/*     */   
/*     */   public DrugRecordRegDTO getHospital(Long ekc207) throws AppException {
/*  35 */     DrugRecordReghosBS bs = new DrugRecordReghosBS();
/*  36 */     return bs.getHospital(ekc207);
/*     */   }
/*     */   
/*     */   public void save(DrugRecordRegDTO dto) throws AppException {
/*  40 */     DrugRecordReghosBS bs = new DrugRecordReghosBS();
/*     */     try {
/*  42 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10014", "2");
/*  43 */       this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC81");
/*  44 */     } catch (Exception e) {
/*  45 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  47 */     bs.save(dto);
/*     */   }
/*     */   public void save2(DrugRecordRegDTO dto) throws Exception {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     KC81_KC82 kc81 = new KC81_KC82();
/*  52 */     CopyIgnoreProperty.copy(dto, kc81);
/*     */     try {
/*  54 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20151", "1");
/*  55 */     } catch (Exception e) {
/*  56 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  58 */     YgBS bs = new YgBS();
/*  59 */     YgDTO ygdto = new YgDTO();
/*  60 */     ygdto.setAaa121("A20154");
/*  61 */     ygdto.setFunctionid("2addec0a4795fef6294a9762a21ae6cd");
/*  62 */     ygdto.setAac001(kc81.getAac001().toString());
/*  63 */     ygdto.setSyncStatus("I");
/*  64 */     ygdto.setEae024("0");
/*  65 */     ygdto.setFromdata("0");
/*  66 */     ygdto.setSystemid("005");
/*     */     
/*  68 */     if (dto.getFlag().equals("1")) {
/*  69 */       kc81.setEkc207(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC207"))));
/*  70 */       kc81.setNumid(DateFactory.getJFJSNUMID());
/*  71 */       kc81.setAae036(HBUtil.getSysdate());
/*  72 */       kc81.setFlagaa(kc81.getFlag());
/*  73 */       kc81.setFlag("0");
/*  74 */       sess.save(kc81);
/*  75 */       ygdto.setSyncStatus("I");
/*  76 */       ygdto.setEae024("0");
/*  77 */     }  if (dto.getFlag().equals("2")) {
/*  78 */       List<KC81_KC82> li = sess.createQuery("from KC81_KC82 where ekc207 in('0'," + dto.getEkc207() + ")").list();
/*  79 */       for (int i = 0; i < li.size(); i++) {
/*  80 */         ((KC81_KC82)li.get(i)).setFlag("5");
/*  81 */         sess.update(li.get(i));
/*     */       } 
/*     */       
/*  84 */       kc81.setNumid(DateFactory.getJFJSNUMID());
/*  85 */       kc81.setAae036(HBUtil.getSysdate());
/*  86 */       kc81.setFlagaa(kc81.getFlag());
/*  87 */       kc81.setFlag("3");
/*     */       
/*  89 */       sess.save(kc81);
/*  90 */       ygdto.setSyncStatus("I");
/*  91 */       ygdto.setEae024("0");
/*     */     } 
/*  93 */     if (dto.getFlag().equals("3")) {
/*  94 */       List<KC81_KC82> li = sess.createQuery("from KC81_KC82 where ekc207 in('0'," + dto.getEkc207() + ")").list();
/*  95 */       for (int i = 0; i < li.size(); i++) {
/*  96 */         ((KC81_KC82)li.get(i)).setFlag("5");
/*  97 */         sess.update(li.get(i));
/*     */       } 
/*  99 */       kc81.setNumid(DateFactory.getJFJSNUMID());
/* 100 */       kc81.setAae036(HBUtil.getSysdate());
/* 101 */       kc81.setFlagaa(kc81.getFlag());
/* 102 */       kc81.setFlag("4");
/*     */       
/* 104 */       sess.save(kc81);
/*     */       
/* 106 */       ygdto.setSyncStatus("I");
/* 107 */       ygdto.setEae024("0");
/*     */     } 
/* 109 */     bs.shouli(ygdto);
/*     */   }
/*     */   public void save3(DrugRecordRegDTO dto) throws Exception {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     List<KC81_KC82> li = sess.createQuery("from KC81_KC82 where numid in(" + dto.getNumids() + ")").list();
/* 114 */     Long aaz002 = null;
/*     */     try {
/* 116 */       aaz002 = BusinessLogBS.initializeBusLog("A20152", "1");
/* 117 */     } catch (Exception e) {
/* 118 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 120 */     YgBS bs = new YgBS();
/* 121 */     YgDTO ygdto = new YgDTO();
/* 122 */     ygdto.setAaa121("A20154");
/* 123 */     ygdto.setFunctionid("54da35ca94b3c05a6fe136b63afb2129");
/* 124 */     ygdto.setSyncStatus("I");
/* 125 */     ygdto.setEae024("0");
/* 126 */     ygdto.setFromdata("0");
/* 127 */     ygdto.setSystemid("005");
/* 128 */     for (int i = 0; i < li.size(); i++) {
/* 129 */       if (dto.getFlag().equals("2")) {
/* 130 */         ((KC81_KC82)li.get(i)).setFlag("2");
/* 131 */         sess.update(li.get(i));
/* 132 */         ygdto.setAac001(((KC81_KC82)li.get(i)).getAac001().toString());
/* 133 */         bs.banli(ygdto);
/*     */         return;
/*     */       } 
/* 136 */       ygdto.setAac001(((KC81_KC82)li.get(i)).getAac001().toString());
/* 137 */       bs.banli(ygdto);
/* 138 */       DrugRecordRegDTO d = new DrugRecordRegDTO();
/* 139 */       CopyIgnoreProperty.copy(li.get(i), d);
/* 140 */       if ("3".equals(((KC81_KC82)li.get(i)).getFlag()))
/* 141 */       { d.setFlag("2"); }
/* 142 */       else if ("4".equals(((KC81_KC82)li.get(i)).getFlag()))
/* 143 */       { d.setFlag("3"); }
/* 144 */       else { d.setFlag("1"); }
/* 145 */        ((KC81_KC82)li.get(i)).setFlag("1");
/* 146 */       d.setMode(dto.getMode());
/* 147 */       sess.update(li.get(i));
/* 148 */       save(d);
/*     */     } 
/*     */   }
/*     */   public void audit() throws AppException {
/* 152 */     BusinessLogBS.eventAudit(this.aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 172 */       BusinessLogBS.auditBusLog(this.aaz002, "1", "2");
/* 173 */     } catch (Exception e) {
/* 174 */       throw new AppException("瀹℃牳鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Double queryDrug(String nd, String ake001, Long aac001) throws AppException {
/* 179 */     DrugRecordRegBS bs = new DrugRecordRegBS();
/* 180 */     if (nd.equals("0")) {
/* 181 */       return bs.queryDrug(ake001, aac001);
/*     */     }
/* 183 */     return bs.queryDrug(nd, ake001, aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\drugrecordreghos\DrugRecordRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
