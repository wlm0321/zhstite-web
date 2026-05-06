/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.InjuryMaternityDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReturnCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcib;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedMaternityEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private InjuryMaternityDTO imDTO;
/*     */   
/*     */   public void setInjuryMaternityDTO(InjuryMaternityDTO imDTO) {
/*  40 */     this.imDTO = imDTO;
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
/*     */ 
/*     */   
/*     */   public InjuryMaternityDTO checkPeople(Long aac001) throws AppException {
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     InjuryMaternityDTO dto = new InjuryMaternityDTO();
/*  56 */     List<Ac20> ac20List = sess.createQuery("from Ac20 b where b.aae140='41' and b.aac001=:aac001").setLong("aac001", aac001.longValue()).list();
/*  57 */     if (ac20List.size() > 0) {
/*  58 */       dto.setFlag("0");
/*     */     } else {
/*  60 */       dto.setFlag("-1");
/*     */     } 
/*  62 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkInfo(InjuryMaternityDTO imDTO) throws AppException {
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     RetCodeDTO rcDTO = new RetCodeDTO();
/*  69 */     List<Ac20> ac20List = sess.createQuery("from Ac20 b where b.aae140='41' and b.aac001=:aac001").setLong("aac001", imDTO.getAac001().longValue()).list();
/*  70 */     Ac20 ac20 = ac20List.get(0);
/*  71 */     if (DateUtil.strDateToNum(imDTO.getAae030()).longValue() < ac20.getAae030().longValue()) {
/*  72 */       rcDTO.setFlag("-1");
/*     */     }
/*  74 */     Query query = sess
/*  75 */       .createQuery("from Kcib a where a.aac001=:aac001 and a.aae030=:aae030 and a.aae016!='2' and a.aka130='51'");
/*  76 */     query.setLong("aac001", imDTO.getAac001().longValue());
/*  77 */     query.setLong("aae030", DateUtil.strDateToNum(imDTO.getAae030()).longValue());
/*  78 */     List<Kcib> kcibList = query.list();
/*  79 */     if (kcibList.size() > 0) {
/*  80 */       rcDTO.setFlag1("-1");
/*     */     } else {
/*     */       
/*  83 */       rcDTO.setFlag1("1");
/*     */     } 
/*  85 */     return rcDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InjuryMaternityDTO subPro(String ekz030) throws AppException {
/*  95 */     InjuryMaternityDTO dto = new InjuryMaternityDTO();
/*  96 */     Long eaa021 = new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyymm"));
/*  97 */     if (ekz030.equals("1")) {
/*  98 */       dto.setEaa022("36");
/*     */     }
/* 100 */     if (ekz030.equals("2")) {
/* 101 */       dto.setEaa022("37");
/*     */     }
/* 103 */     if (ekz030.equals("3")) {
/* 104 */       dto.setEaa022("38");
/*     */     }
/* 106 */     YearPolicyParaBS yppbs = new YearPolicyParaBS();
/* 107 */     dto.setElc007(Double.valueOf(yppbs.getYearPolicyPara(dto.getEaa022(), eaa021)));
/* 108 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ReturnCodeDTO save(InjuryMaternityDTO imDTO) throws AppException {
/* 119 */     ReturnCodeDTO recDTO = new ReturnCodeDTO();
/* 120 */     HBSession sess = HBUtil.getHBSession();
/* 121 */     Kcib kcib = new Kcib();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 126 */     String Rv_errmsg = null;
/* 127 */     Date sysDate = new Date(HBUtil.getSysdate().getTime());
/* 128 */     Connection conn = sess.connection();
/*     */     
/*     */     try {
/* 131 */       CallableStatement proc = conn.prepareCall("{?=call Sim_Medpublic.F_Getmdyearbase(?,?)}");
/* 132 */       proc.setDate(2, sysDate);
/* 133 */       proc.registerOutParameter(1, 4);
/* 134 */       proc.registerOutParameter(3, 12);
/* 135 */       proc.execute();
/* 136 */       Integer ybnd = Integer.valueOf(proc.getInt(1));
/* 137 */       Rv_errmsg = proc.getString(3);
/* 138 */     } catch (SQLException e) {
/* 139 */       throw new AppException(Rv_errmsg, e);
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 173 */     sess.save(kcib);
/* 174 */     return recDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\MedMaternityEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
