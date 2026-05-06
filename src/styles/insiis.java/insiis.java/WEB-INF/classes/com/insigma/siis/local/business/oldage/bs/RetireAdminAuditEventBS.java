/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditBackDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic08;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class RetireAdminAuditEventBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   RetireAdminAuditDTO retireAdminAuditDto;
/*     */   
/*     */   public void setRetireAdminAuditDTO(RetireAdminAuditDTO retireAdminAuditDto) {
/*  34 */     this.retireAdminAuditDto = retireAdminAuditDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     Ic08 ic08 = new Ic08();
/*  44 */     ic08.setAaz308(this.retireAdminAuditDto.getAaz308());
/*  45 */     ic08.setAaz002(this.retireAdminAuditDto.getAaz002());
/*  46 */     ic08.setAac001(this.retireAdminAuditDto.getAac001());
/*  47 */     ic08.setAaz159(this.retireAdminAuditDto.getAaz159());
/*  48 */     ic08.setAaz001(this.retireAdminAuditDto.getAaz001());
/*  49 */     ic08.setAae140("10");
/*  50 */     ic08.setAic161("20");
/*  51 */     ic08.setAic162((new SysCal()).getSysdate());
/*  52 */     ic08.setAac007((new SysCal()).getSysdate());
/*  53 */     ic08.setAae200(new Long(0L));
/*  54 */     ic08.setAaa154("000");
/*  55 */     ic08.setAaa152("00");
/*  56 */     ic08.setAac022(new Long(0L));
/*  57 */     ic08.setAae203(new Long(0L));
/*  58 */     ic08.setAac019("0");
/*  59 */     ic08.setEac065(new Long(0L));
/*  60 */     ic08.setAae204(new Long(0L));
/*  61 */     ic08.setEic011("1");
/*  62 */     ic08.setEkc003("0");
/*  63 */     ic08.setAae100("1");
/*  64 */     ic08.setAae199(this.retireAdminAuditDto.getAaz001n());
/*  65 */     ic08.setEac120(this.retireAdminAuditDto.getEac120());
/*  66 */     ic08.setAae013(this.retireAdminAuditDto.getAae013());
/*  67 */     sess.save(ic08);
/*  68 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetireAdminAuditBackDTO checkAudit(Long aac001) throws AppException {
/*  90 */     Query query = HBUtil.getHBSession().createQuery("from Ic08 where aac001=:aac001");
/*  91 */     query.setLong("aac001", aac001.longValue());
/*  92 */     List<Ic08> oldLst = query.list();
/*  93 */     if (!oldLst.isEmpty()) {
/*  94 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧緟閫€浼戜汉鍛樺崟浣嶅彉鏇?");
/*     */     }
/*     */     
/*  97 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  98 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonUnit(aac001, "10");
/*     */     
/* 100 */     if (personelDto.getEac070().equals("0"))
/* 101 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗭紙鍦ㄨ亴杞€€浼戯級涓氬姟锛?); 
/* 102 */     if (!personelDto.getEac070().equals("1")) {
/* 103 */       throw new AppException("璇ヤ汉鍛樺凡閫€浼戯紝涓嶈兘鍔炵悊姝や笟鍔★紒");
/*     */     }
/*     */     
/* 106 */     RetireAdminAuditBackDTO dto = new RetireAdminAuditBackDTO();
/*     */     
/* 108 */     dto.setAaz001n(personelDto.getAaz001());
/* 109 */     dto.setAaz159(personelDto.getAaz159());
/*     */     
/* 111 */     Ab01 ab01 = (Ab01)HBUtil.getHBSession().load(Ab01.class, personelDto.getAaz001());
/* 112 */     dto.setAab001n(ab01.getAab001());
/*     */     
/* 114 */     Ae10 ae10 = (Ae10)HBUtil.getHBSession().load(Ae10.class, personelDto.getAaz001());
/* 115 */     dto.setAab004n(ae10.getAab004());
/*     */     
/* 117 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\RetireAdminAuditEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
