/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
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
/*     */ public class MedInjuryEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private InjuryMaternityDTO imDTO;
/*     */   
/*     */   public void setInjuryMaternityDTO(InjuryMaternityDTO imDTO) {
/*  39 */     this.imDTO = imDTO;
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
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     InjuryMaternityDTO dto = new InjuryMaternityDTO();
/*  55 */     List<Ac20> ac20List = sess.createQuery("from Ac20 b where b.aae140='31' and b.aac001=:aac001").setLong("aac001", aac001.longValue()).list();
/*  56 */     if (ac20List.size() > 0) {
/*  57 */       dto.setFlag("0");
/*     */     } else {
/*  59 */       dto.setFlag("-1");
/*     */     } 
/*  61 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkInfo(InjuryMaternityDTO imDTO) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     RetCodeDTO rcDTO = new RetCodeDTO();
/*  68 */     List<Ac20> ac20List = sess.createQuery("from Ac20 b where b.aae140='31' and b.aac001=:aac001").setLong("aac001", imDTO.getAac001().longValue()).list();
/*  69 */     Ac20 ac20 = ac20List.get(0);
/*  70 */     if (DateUtil.strDateToNum(imDTO.getAae030()).longValue() < ac20.getAae030().longValue()) {
/*  71 */       rcDTO.setFlag("-1");
/*     */     }
/*  73 */     Query query = sess
/*  74 */       .createQuery("from Kcib a where a.aac001=:aac001 and a.aae030=:aae030 and a.aae016!='2' and a.aka130='41'");
/*  75 */     query.setLong("aac001", imDTO.getAac001().longValue());
/*  76 */     query.setLong("aae030", DateUtil.strDateToNum(imDTO.getAae030()).longValue());
/*  77 */     List<Kcib> kcibList = query.list();
/*  78 */     if (kcibList.size() > 0) {
/*  79 */       rcDTO.setFlag1("-1");
/*     */     } else {
/*  81 */       rcDTO.setFlag1("1");
/*     */     } 
/*  83 */     return rcDTO;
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
/*  94 */     ReturnCodeDTO recDTO = new ReturnCodeDTO();
/*  95 */     HBSession sess = HBUtil.getHBSession();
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
/* 116 */     Kcib kcib = new Kcib();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 121 */     String Rv_errmsg = null;
/* 122 */     Date sysDate = new Date(HBUtil.getSysdate().getTime());
/* 123 */     Connection conn = sess.connection();
/*     */     
/*     */     try {
/* 126 */       CallableStatement proc = conn.prepareCall("{?=call Sim_Medpublic.F_Getmdyearbase(?,?)}");
/* 127 */       proc.setDate(2, sysDate);
/* 128 */       proc.registerOutParameter(1, 4);
/* 129 */       proc.registerOutParameter(3, 12);
/* 130 */       proc.execute();
/* 131 */       Integer ybnd = Integer.valueOf(proc.getInt(1));
/* 132 */       Rv_errmsg = proc.getString(3);
/* 133 */     } catch (SQLException e) {
/* 134 */       throw new AppException(Rv_errmsg, e);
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
/*     */ 
/*     */     
/* 170 */     sess.save(kcib);
/*     */     
/* 172 */     return recDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\MedInjuryEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
