/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify.MediCareDzHzDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify.MediCareSaveDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.List;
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
/*     */ public class MedicareDzHzBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(MediCareSaveDTO dto) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     SysCal syscal = new SysCal();
/*  34 */     List<MediCareDzHzDTO> Lst = dto.getAc01Data();
/*  35 */     for (int i = 0; i < Lst.size(); i++) {
/*  36 */       Long aac001 = ((MediCareDzHzDTO)Lst.get(i)).getAac001();
/*  37 */       String aae022 = ((MediCareDzHzDTO)Lst.get(i)).getAae022();
/*  38 */       Long aae003 = ((MediCareDzHzDTO)Lst.get(i)).getAae035();
/*  39 */       Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in('20') ");
/*  40 */       query.setLong("aac001", aac001.longValue());
/*  41 */       List<Ac20> ac20Lst = query.list();
/*  42 */       Long aaz159 = Long.valueOf(0L);
/*  43 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  44 */         aaz159 = ((Ac20)ac20Lst.get(0)).getAaz159();
/*     */       }
/*  46 */       Ac43 ac43 = new Ac43();
/*  47 */       ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223").toString()));
/*  48 */       ac43.setEaz058(Long.valueOf(0L));
/*  49 */       ac43.setEaz035(Long.valueOf(0L));
/*  50 */       ac43.setAaa027("330400");
/*  51 */       ac43.setAae002(syscal.getOpym());
/*  52 */       ac43.setAae003(aae003);
/*  53 */       ac43.setAaa115("1");
/*  54 */       ac43.setEac066(null);
/*  55 */       ac43.setAac013(null);
/*  56 */       ac43.setAab033("0");
/*  57 */       ac43.setAac001(aac001);
/*  58 */       if (Double.valueOf(aae022).doubleValue() == 15.0D) {
/*  59 */         ac43.setAaz001(Long.valueOf(6406L));
/*     */       } else {
/*  61 */         ac43.setAaz001(Long.valueOf(40374L));
/*     */       } 
/*  63 */       ac43.setAae140("20");
/*  64 */       ac43.setEac003(Long.valueOf(1L));
/*  65 */       ac43.setEac002("0");
/*  66 */       ac43.setAaz289(Long.valueOf(0L));
/*  67 */       ac43.setAic020(Double.valueOf(2112.0D));
/*  68 */       ac43.setAae020(Double.valueOf(0.0D));
/*  69 */       ac43.setAae021(Double.valueOf(0.0D));
/*  70 */       ac43.setAae022(Double.valueOf(aae022));
/*  71 */       ac43.setAae024(Double.valueOf(0.0D));
/*  72 */       ac43.setAae025(Double.valueOf(0.0D));
/*  73 */       ac43.setAae026(Double.valueOf(0.0D));
/*  74 */       ac43.setAae027(Double.valueOf(0.0D));
/*  75 */       ac43.setAae028(Double.valueOf(0.0D));
/*  76 */       ac43.setAae029(Double.valueOf(0.0D));
/*  77 */       ac43.setAae023(Double.valueOf(0.0D));
/*  78 */       ac43.setAae058(ac43.getAae022());
/*  79 */       ac43.setAae017("0");
/*  80 */       ac43.setAae078("1");
/*  81 */       ac43.setAaz159(aaz159);
/*  82 */       ac43.setAaz157(Long.valueOf(0L));
/*  83 */       ac43.setEzd001("29");
/*  84 */       ac43.setAaz308(Long.valueOf(0L));
/*  85 */       ac43.setAae079(DateUtil.stringToDate(dto.getAae079().toString(), "yyyyMMdd"));
/*  86 */       ac43.setAaa121("A90114");
/*  87 */       sess.save(ac43);
/*     */ 
/*     */       
/*     */       try {
/*  91 */         CallableStatement proc = sess.connection().prepareCall(
/*  92 */             "{call Sim_Medicare.p_DZForZmzy(?,?,?,?,?)}");
/*  93 */         proc.setLong(1, aac001.longValue());
/*  94 */         proc.setLong(2, aae003.longValue());
/*  95 */         proc.setString(3, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  96 */         proc.registerOutParameter(4, 4);
/*  97 */         proc.registerOutParameter(5, 12);
/*  98 */         proc.execute();
/*  99 */         int return_ret = proc.getInt(4);
/* 100 */         String return_msg = proc.getString(5);
/* 101 */         proc.close();
/* 102 */         if (return_ret == -1) {
/* 103 */           throw new AppException(return_msg);
/*     */         }
/* 105 */       } catch (Exception e) {
/* 106 */         throw new AppException("璋冪敤鍖讳繚涓笎鍒掕处杩囩▼寮傚父", e);
/*     */       } 
/*     */     } 
/* 109 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\MedicareDzHzBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
