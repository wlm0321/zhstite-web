/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BalanceBillBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.planwithinback.PlanWithinBackDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class PlanWithinBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(PlanWithinBackDTO dto) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae140=:aae140  ");
/*  31 */     query.setLong("aac001", dto.getAac001().longValue());
/*  32 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  33 */     query.setString("aae140", dto.getAae140());
/*  34 */     List<Ac20> ac20List = query.list();
/*  35 */     if (ac20List.size() > 0) {
/*  36 */       Ac45 ac45 = new Ac45();
/*  37 */       ac45.setAaz308(dto.getAaz308());
/*  38 */       ac45.setAaa121("A20086");
/*  39 */       ac45.setAaz157(((Ac20)ac20List.get(0)).getAaz157());
/*  40 */       ac45.setAaz159(((Ac20)ac20List.get(0)).getAaz159());
/*  41 */       ac45.setAaz001(((Ac20)ac20List.get(0)).getAaz001());
/*  42 */       ac45.setAac001(((Ac20)ac20List.get(0)).getAac001());
/*  43 */       ac45.setAae140(dto.getAae140());
/*  44 */       ac45.setAab033(dto.getAab033());
/*  45 */       ac45.setEaa035(dto.getEaa035());
/*  46 */       ac45.setAaa115("8");
/*  47 */       ac45.setEaz133(dto.getEaz133());
/*  48 */       System.out.println(dto.getEaz036());
/*  49 */       ac45.setEaz036(dto.getEaz036());
/*  50 */       ac45.setEaz037(dto.getEaz037());
/*  51 */       ac45.setEac003(Long.valueOf(0L));
/*  52 */       ac45.setAic020(Double.valueOf(0.0D));
/*  53 */       ac45.setEaa048(Double.valueOf(0.0D));
/*  54 */       ac45.setAae020(Double.valueOf(0.0D));
/*  55 */       ac45.setAae021(Double.valueOf(0.0D));
/*  56 */       ac45.setAae022(dto.getAae022());
/*  57 */       ac45.setAae023(Double.valueOf(0.0D));
/*  58 */       ac45.setAae024(Double.valueOf(0.0D));
/*  59 */       ac45.setAae025(Double.valueOf(0.0D));
/*  60 */       ac45.setAae026(Double.valueOf(0.0D));
/*  61 */       ac45.setAae027(Double.valueOf(0.0D));
/*  62 */       ac45.setAae028(Double.valueOf(0.0D));
/*  63 */       ac45.setAae029(Double.valueOf(0.0D));
/*  64 */       ac45.setAae160(null);
/*  65 */       ac45.setEzd001(null);
/*  66 */       ac45.setEzd017(null);
/*  67 */       ac45.setEab009(null);
/*  68 */       sess.save(ac45);
/*     */     } else {
/*  70 */       Ac45 ac45 = new Ac45();
/*  71 */       ac45.setAaz308(dto.getAaz308());
/*  72 */       ac45.setAaa121("A20086");
/*  73 */       ac45.setAaz157(Long.valueOf(0L));
/*  74 */       ac45.setAaz159(Long.valueOf(0L));
/*  75 */       ac45.setAaz001(dto.getAaz001());
/*  76 */       ac45.setAac001(dto.getAac001());
/*  77 */       ac45.setAae140(dto.getAae140());
/*  78 */       ac45.setAab033(dto.getAab033());
/*  79 */       ac45.setEaa035(dto.getEaa035());
/*  80 */       ac45.setAaa115("8");
/*  81 */       ac45.setEaz133(dto.getEaz133());
/*  82 */       System.out.println(dto.getEaz036());
/*  83 */       ac45.setEaz036(dto.getEaz036());
/*  84 */       ac45.setEaz037(dto.getEaz037());
/*  85 */       ac45.setEac003(Long.valueOf(0L));
/*  86 */       ac45.setAic020(Double.valueOf(0.0D));
/*  87 */       ac45.setEaa048(Double.valueOf(0.0D));
/*  88 */       ac45.setAae020(Double.valueOf(0.0D));
/*  89 */       ac45.setAae021(Double.valueOf(0.0D));
/*  90 */       ac45.setAae022(dto.getAae022());
/*  91 */       ac45.setAae023(Double.valueOf(0.0D));
/*  92 */       ac45.setAae024(Double.valueOf(0.0D));
/*  93 */       ac45.setAae025(Double.valueOf(0.0D));
/*  94 */       ac45.setAae026(Double.valueOf(0.0D));
/*  95 */       ac45.setAae027(Double.valueOf(0.0D));
/*  96 */       ac45.setAae028(Double.valueOf(0.0D));
/*  97 */       ac45.setAae029(Double.valueOf(0.0D));
/*  98 */       ac45.setAae160(null);
/*  99 */       ac45.setEzd001(null);
/* 100 */       ac45.setEzd017(null);
/* 101 */       ac45.setEab009(null);
/* 102 */       sess.save(ac45);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     Query query = sess.createQuery("from Aa50 a where a.aaz002=:aaz002");
/* 110 */     query.setLong("aaz002", businessID.longValue());
/* 111 */     List<Aa50> aa50List = query.list();
/* 112 */     Long eaz035 = Long.valueOf(HBUtil.getSequence("SQ_EAZ035").toString());
/* 113 */     if (aa50List.size() > 0) {
/* 114 */       Query query2 = sess.createQuery("from Ac45 a where a.aaz308=:aaz308");
/* 115 */       query2.setLong("aaz308", ((Aa50)aa50List.get(0)).getAaz308().longValue());
/* 116 */       List<Ac45> ac45List = query2.list();
/* 117 */       if (ac45List.size() > 0) {
/* 118 */         Ac43 ac43 = new Ac43();
/* 119 */         CopyIgnoreProperty.copy(ac45List.get(0), ac43);
/* 120 */         ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 121 */         ac43.setAae002((new SysCal()).getOpym());
/* 122 */         ac43.setEaz035(eaz035);
/* 123 */         ac43.setEaz058(Long.valueOf(0L));
/* 124 */         ac43.setAae003(((Ac45)ac45List.get(0)).getEaz037());
/* 125 */         ac43.setEac002("0");
/* 126 */         ac43.setEac003(Long.valueOf(0L));
/* 127 */         ac43.setAae058(((Ac45)ac45List.get(0)).getAae022());
/* 128 */         ac43.setAaz289(Long.valueOf(0L));
/* 129 */         ac43.setAae017("0");
/* 130 */         ac43.setAae078("0");
/* 131 */         ac43.setEzd001("00");
/* 132 */         sess.save(ac43);
/*     */       } else {
/* 134 */         throw new AppException("娌℃湁璇ヤ汉鍛樿ˉ缂翠簨浠?);
/*     */       } 
/*     */       
/* 137 */       String flag = ((Ac45)ac45List.get(0)).getEaa035();
/* 138 */       String username = "";
/*     */       try {
/* 140 */         username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 141 */       } catch (Exception e) {
/* 142 */         username = "hzzdsh";
/*     */       } 
/*     */       
/* 145 */       BalanceBillBS bs = new BalanceBillBS();
/* 146 */       bs.creatBalanceBill(eaz035, ((Ac45)ac45List.get(0)).getAaa121(), (new SysCal()).getOpym(), username, ((Ac45)ac45List.get(0)).getEaz133());
/* 147 */       if ("2".equals(flag)) {
/*     */         
/* 149 */         bs.atifycollectPeson(eaz035, ((Ac45)ac45List.get(0)).getEaz133(), username);
/* 150 */         FinanceTradeInterface ftce = new FinanceTradeInterface();
/* 151 */         List<FinanceTradeInterfaceDTO> ftdtolist = new ArrayList<FinanceTradeInterfaceDTO>();
/* 152 */         HBSession session = HBUtil.getHBSession();
/* 153 */         Query queryab10 = session.createQuery(" from Ab10 a where a.eaz035=:eaz035 ");
/* 154 */         queryab10.setLong("eaz035", eaz035.longValue());
/* 155 */         List<Ab10> ab10Lst = queryab10.list();
/* 156 */         if (ab10Lst != null && !ab10Lst.isEmpty()) {
/* 157 */           for (int i = 0; i < ab10Lst.size(); i++) {
/* 158 */             FinanceTradeInterfaceDTO dto1 = new FinanceTradeInterfaceDTO();
/* 159 */             dto1.setEad001(((Ab10)ab10Lst.get(i)).getEad001());
/* 160 */             dto1.setFlag("0");
/* 161 */             ftdtolist.add(dto1);
/*     */           } 
/*     */         }
/* 164 */         if (((Ac45)ac45List.get(0)).getEaz133().equals("1")) {
/* 165 */           ftce.FinanceCZ615Trade(Long.valueOf(0L), ((Ac45)ac45List.get(0)).getAaz001(), ftdtolist, ((Ac45)ac45List.get(0)).getEab009());
/*     */         } else {
/* 167 */           ftce.FinanceCZ615Trade(((Ac45)ac45List.get(0)).getAac001(), Long.valueOf(0L), ftdtolist, ((Ac45)ac45List.get(0)).getEab009());
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 172 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */   
/*     */   public void isRepeatPayment(Long aac001, String aae140, Long eaz036, Long eaz037) throws AppException {
/* 176 */     HBSession sess = HBUtil.getHBSession();
/* 177 */     Query query = sess.createQuery("from Ac43 where  aac001=:aac001 and aae140=:aae140 and eac002 = '0' and aae017='0' and aaa115 not in ('009','039','029') and eac003>0 and aae003 between :eaz036 and :eaz037");
/*     */     
/* 179 */     query.setLong("aac001", aac001.longValue());
/* 180 */     query.setString("aae140", aae140);
/* 181 */     query.setLong("eaz036", eaz036.longValue());
/* 182 */     query.setLong("eaz037", eaz037.longValue());
/* 183 */     List<Ac43> list = query.list();
/* 184 */     if (list.size() > 0)
/* 185 */       throw new AppException("璇ユ椂闂存璇ラ櫓绉嶅凡缁忔湁缂磋垂浜?); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\PlanWithinBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
