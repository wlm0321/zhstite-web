/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.HrEnterAccountDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcic;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HrEnterAccountBS
/*     */   extends BSSupport
/*     */ {
/*     */   private HrEnterAccountDTO heDTO;
/*     */   
/*     */   public HrEnterAccountDTO checkPeople(Long aac001) throws AppException {
/*  49 */     HrEnterAccountDTO dto = new HrEnterAccountDTO();
/*  50 */     MedicalCommonBS mcBS = new MedicalCommonBS();
/*  51 */     String dylb = MedicalCommonBS.getPerMedType(aac001);
/*  52 */     if (dylb.equals("31") || dylb.equals("35") || dylb.equals("13") || dylb.equals("19") || dylb.equals("23") || dylb.equals("24") || dylb.equals("27") || dylb.equals("32") || dylb.equals("34")) {
/*  53 */       dto.setFlag("0");
/*     */     } else {
/*  55 */       dto.setFlag("-1");
/*     */     } 
/*  57 */     Long eaa021 = new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyymm"));
/*  58 */     if (dylb.equals("31") || dylb.equals("35") || dylb.equals("34")) {
/*  59 */       dto.setEaa022("23");
/*  60 */       YearPolicyParaBS yppbs = new YearPolicyParaBS();
/*  61 */       dto.setEke083(Double.valueOf(yppbs.getYearPolicyPara(dto.getEaa022(), eaa021)));
/*     */     } 
/*  63 */     if (dylb.equals("13") || dylb.equals("19") || dylb.equals("23") || dylb.equals("27")) {
/*  64 */       dto.setEaa022("24");
/*  65 */       YearPolicyParaBS yppbs = new YearPolicyParaBS();
/*  66 */       dto.setEke083(Double.valueOf(yppbs.getYearPolicyPara(dto.getEaa022(), eaa021)));
/*     */     } 
/*  68 */     if (dylb.equals("24")) {
/*  69 */       dto.setEaa022("25");
/*  70 */       YearPolicyParaBS yppbs = new YearPolicyParaBS();
/*  71 */       dto.setEke083(Double.valueOf(yppbs.getYearPolicyPara(dto.getEaa022(), eaa021)));
/*     */     } 
/*  73 */     if (dylb.equals("32")) {
/*  74 */       dto.setEaa022("26");
/*  75 */       YearPolicyParaBS yppbs = new YearPolicyParaBS();
/*  76 */       dto.setEke083(Double.valueOf(yppbs.getYearPolicyPara(dto.getEaa022(), eaa021)));
/*     */     } 
/*     */     
/*  79 */     return dto;
/*     */   }
/*     */   
/*     */   public HrEnterAccountDTO checkInfo(Long aac001) throws AppException {
/*     */     Integer ybnd;
/*  84 */     HBSession sess = HBUtil.getHBSession();
/*  85 */     HrEnterAccountDTO dto = new HrEnterAccountDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  90 */     String Rv_errmsg = null;
/*  91 */     Date sysDate = new Date(HBUtil.getSysdate().getTime());
/*  92 */     Connection conn = sess.connection();
/*     */     
/*     */     try {
/*  95 */       CallableStatement proc = conn.prepareCall("{?=call Sim_Medpublic.F_Getmdyearbase(?,?)}");
/*  96 */       proc.setDate(2, sysDate);
/*  97 */       proc.registerOutParameter(1, 4);
/*  98 */       proc.registerOutParameter(3, 12);
/*  99 */       proc.execute();
/* 100 */       ybnd = Integer.valueOf(proc.getInt(1));
/* 101 */       Rv_errmsg = proc.getString(3);
/* 102 */     } catch (SQLException e) {
/* 103 */       throw new AppException(Rv_errmsg, e);
/*     */     } 
/* 105 */     dto.setEke054(new Long(ybnd.intValue()));
/* 106 */     Query query = sess
/* 107 */       .createQuery("from Kc25 a where a.ekz006 is null and a.aac001=:aac001 and a.eke054=:eke054 ");
/* 108 */     query.setLong("aac001", aac001.longValue());
/* 109 */     query.setLong("eke054", dto.getEke054().longValue());
/* 110 */     List<Kc25> kc25List = query.list();
/* 111 */     if (kc25List.size() > 0) {
/* 112 */       dto.setFlag("-1");
/*     */     } else {
/*     */       
/* 115 */       dto.setFlag("0");
/*     */     } 
/* 117 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Integer ybnd;
/* 128 */     HBSession sess = HBUtil.getHBSession();
/* 129 */     Kcic kcic = new Kcic();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 134 */     String Rv_errmsg = null;
/* 135 */     Date sysDate = new Date(HBUtil.getSysdate().getTime());
/* 136 */     Connection conn = sess.connection();
/*     */     
/*     */     try {
/* 139 */       CallableStatement proc = conn.prepareCall("{?=call Sim_Medpublic.F_Getmdyearbase(?,?)}");
/* 140 */       proc.setDate(2, sysDate);
/* 141 */       proc.registerOutParameter(1, 4);
/* 142 */       proc.registerOutParameter(3, 12);
/* 143 */       proc.execute();
/* 144 */       ybnd = Integer.valueOf(proc.getInt(1));
/* 145 */       Rv_errmsg = proc.getString(3);
/* 146 */     } catch (SQLException e) {
/* 147 */       throw new AppException(Rv_errmsg, e);
/*     */     } 
/* 149 */     kcic.setEke054(new Long(ybnd.intValue()));
/* 150 */     kcic.setAaz002(this.heDTO.getAaz002());
/* 151 */     kcic.setAaz308(this.heDTO.getAaz308());
/* 152 */     kcic.setEkz031(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ031"))));
/* 153 */     Long aac001 = this.heDTO.getAac001();
/* 154 */     kcic.setAac001(aac001);
/* 155 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/* 157 */       tmp = MedicalCommonBS.getQualification(aac001, HBUtil.getSysdate());
/* 158 */     } catch (Exception e) {
/* 159 */       e.printStackTrace();
/*     */     } 
/* 161 */     this.heDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/* 162 */     kcic.setAkc021((String)tmp.get(Integer.valueOf(2)));
/* 163 */     PersonnelInsuranceBS piBS = new PersonnelInsuranceBS();
/*     */     
/* 165 */     kcic.setAaz159(piBS.getPersonnelInsuranceOne(this.heDTO.getAac001().longValue(), this.heDTO.getEae020()).getAaz159());
/* 166 */     kcic.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 167 */     kcic.setAae036(HBUtil.getSysdate());
/* 168 */     kcic.setEke083(this.heDTO.getEke083());
/* 169 */     kcic.setAae016("0");
/* 170 */     sess.save(kcic);
/* 171 */     return null;
/*     */   }
/*     */   
/*     */   public HrEnterAccountDTO getHeDTO() {
/* 175 */     return this.heDTO;
/*     */   }
/*     */   
/*     */   public void setHeDTO(HrEnterAccountDTO heDTO) {
/* 179 */     this.heDTO = heDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\HrEnterAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
