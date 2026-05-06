/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.drugrecordreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.DrugRecordRegBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.entity.KC81_KC82;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreg.DrugRecordRegDTO;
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
/*  29 */     DrugRecordRegBS bs = new DrugRecordRegBS();
/*  30 */     return bs.isTheBody(aac001);
/*     */   }
/*     */   
/*     */   public DrugRecordRegDTO getHospital(Long ekc207) throws AppException {
/*  34 */     DrugRecordRegBS bs = new DrugRecordRegBS();
/*  35 */     return bs.getHospital(ekc207);
/*     */   }
/*     */   
/*     */   public void save(DrugRecordRegDTO dto) throws AppException {
/*  39 */     DrugRecordRegBS bs = new DrugRecordRegBS();
/*     */     try {
/*  41 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10014", "2");
/*  42 */       this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC81");
/*  43 */     } catch (Exception e) {
/*  44 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  46 */     bs.save(dto);
/*     */   }
/*     */   public void save2(DrugRecordRegDTO dto) throws Exception {
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     KC81_KC82 kc81 = new KC81_KC82();
/*  51 */     CopyIgnoreProperty.copy(dto, kc81);
/*     */     try {
/*  53 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20151", "1");
/*  54 */     } catch (Exception e) {
/*  55 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  57 */     YgBS bs = new YgBS();
/*  58 */     YgDTO ygdto = new YgDTO();
/*  59 */     ygdto.setAaa121("A20154");
/*  60 */     ygdto.setFunctionid("2addec0a4795fef6294a9762a21ae6cd");
/*  61 */     ygdto.setAac001(kc81.getAac001().toString());
/*  62 */     ygdto.setSyncStatus("I");
/*  63 */     ygdto.setEae024("0");
/*  64 */     ygdto.setFromdata("0");
/*  65 */     ygdto.setSystemid("005");
/*     */     
/*  67 */     if (dto.getFlag().equals("1")) {
/*  68 */       kc81.setEkc207(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC207"))));
/*  69 */       kc81.setNumid(DateFactory.getJFJSNUMID());
/*  70 */       kc81.setAae036(HBUtil.getSysdate());
/*  71 */       kc81.setFlagaa(kc81.getFlag());
/*  72 */       kc81.setFlag("0");
/*  73 */       sess.save(kc81);
/*  74 */       ygdto.setSyncStatus("I");
/*  75 */       ygdto.setEae024("0");
/*  76 */     }  if (dto.getFlag().equals("2")) {
/*  77 */       List<KC81_KC82> li = sess.createQuery("from KC81_KC82 where ekc207 in('0'," + dto.getEkc207() + ")").list();
/*  78 */       for (int i = 0; i < li.size(); i++) {
/*  79 */         ((KC81_KC82)li.get(i)).setFlag("5");
/*  80 */         sess.update(li.get(i));
/*     */       } 
/*     */       
/*  83 */       kc81.setNumid(DateFactory.getJFJSNUMID());
/*  84 */       kc81.setAae036(HBUtil.getSysdate());
/*  85 */       kc81.setFlagaa(kc81.getFlag());
/*  86 */       kc81.setFlag("3");
/*     */       
/*  88 */       sess.save(kc81);
/*  89 */       ygdto.setSyncStatus("I");
/*  90 */       ygdto.setEae024("0");
/*     */     } 
/*  92 */     if (dto.getFlag().equals("3")) {
/*  93 */       List<KC81_KC82> li = sess.createQuery("from KC81_KC82 where ekc207 in('0'," + dto.getEkc207() + ")").list();
/*  94 */       for (int i = 0; i < li.size(); i++) {
/*  95 */         ((KC81_KC82)li.get(i)).setFlag("5");
/*  96 */         sess.update(li.get(i));
/*     */       } 
/*  98 */       kc81.setNumid(DateFactory.getJFJSNUMID());
/*  99 */       kc81.setAae036(HBUtil.getSysdate());
/* 100 */       kc81.setFlagaa(kc81.getFlag());
/* 101 */       kc81.setFlag("4");
/*     */       
/* 103 */       sess.save(kc81);
/*     */       
/* 105 */       ygdto.setSyncStatus("I");
/* 106 */       ygdto.setEae024("0");
/*     */     } 
/* 108 */     bs.shouli(ygdto);
/*     */   }
/*     */   public void save3(DrugRecordRegDTO dto) throws Exception {
/* 111 */     HBSession sess = HBUtil.getHBSession();
/* 112 */     List<KC81_KC82> li = sess.createQuery("from KC81_KC82 where numid in(" + dto.getNumids() + ")").list();
/* 113 */     Long aaz002 = null;
/*     */     try {
/* 115 */       aaz002 = BusinessLogBS.initializeBusLog("A20152", "1");
/* 116 */     } catch (Exception e) {
/* 117 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 119 */     YgBS bs = new YgBS();
/* 120 */     YgDTO ygdto = new YgDTO();
/* 121 */     ygdto.setAaa121("A20154");
/* 122 */     ygdto.setFunctionid("54da35ca94b3c05a6fe136b63afb2129");
/* 123 */     ygdto.setSyncStatus("I");
/* 124 */     ygdto.setEae024("0");
/* 125 */     ygdto.setFromdata("0");
/* 126 */     ygdto.setSystemid("005");
/* 127 */     for (int i = 0; i < li.size(); i++) {
/* 128 */       if (dto.getFlag().equals("2")) {
/* 129 */         ((KC81_KC82)li.get(i)).setFlag("2");
/* 130 */         sess.update(li.get(i));
/* 131 */         ygdto.setAac001(((KC81_KC82)li.get(i)).getAac001().toString());
/* 132 */         bs.banli(ygdto);
/*     */         return;
/*     */       } 
/* 135 */       ygdto.setAac001(((KC81_KC82)li.get(i)).getAac001().toString());
/* 136 */       bs.banli(ygdto);
/* 137 */       DrugRecordRegDTO d = new DrugRecordRegDTO();
/* 138 */       CopyIgnoreProperty.copy(li.get(i), d);
/* 139 */       if ("3".equals(((KC81_KC82)li.get(i)).getFlag()))
/* 140 */       { d.setFlag("2"); }
/* 141 */       else if ("4".equals(((KC81_KC82)li.get(i)).getFlag()))
/* 142 */       { d.setFlag("3"); }
/* 143 */       else { d.setFlag("1"); }
/* 144 */        ((KC81_KC82)li.get(i)).setFlag("1");
/* 145 */       d.setMode(dto.getMode());
/* 146 */       sess.update(li.get(i));
/* 147 */       save(d);
/*     */     } 
/*     */   }
/*     */   public void audit() throws AppException {
/* 151 */     BusinessLogBS.eventAudit(this.aaz002, (IEventAudit)new Object(this));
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
/* 171 */       BusinessLogBS.auditBusLog(this.aaz002, "1", "2");
/* 172 */     } catch (Exception e) {
/* 173 */       throw new AppException("瀹℃牳鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Double queryDrug(String nd, String ake001, Long aac001) throws AppException {
/* 178 */     DrugRecordRegBS bs = new DrugRecordRegBS();
/* 179 */     if (nd.equals("0")) {
/* 180 */       return bs.queryDrug(ake001, aac001);
/*     */     }
/* 182 */     return bs.queryDrug(nd, ake001, aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\drugrecordreg\DrugRecordRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
