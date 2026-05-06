/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jblxalter.JblxAlterDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JblxAlterBS
/*    */   extends BSSupport
/*    */ {
/*    */   JblxAlterDTO dtos;
/*    */   
/*    */   public JblxAlterDTO getDtos() {
/* 34 */     return this.dtos;
/*    */   }
/*    */   public void setDtos(JblxAlterDTO dtos) {
/* 37 */     this.dtos = dtos;
/*    */   }
/*    */   public void save() throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 42 */     Query query1 = sess.createQuery("from Ac01 where aac001=:aac001 ");
/* 43 */     query1.setLong("aac001", Long.valueOf(this.dtos.getAac001()).longValue());
/* 44 */     List<Ac01> ac01List1 = query1.list();
/* 45 */     Ac01 ac01 = ac01List1.get(0);
/*    */     
/* 47 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 48 */     eventDto.setAaz002(this.dtos.getAaz002());
/* 49 */     eventDto.setAaz309("AC30");
/* 50 */     Long aaz308_ac30 = null;
/*    */     try {
/* 52 */       aaz308_ac30 = 
/* 53 */         BusinessLogBS.initializeBusEvent(eventDto);
/* 54 */     } catch (Exception e) {
/* 55 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*    */     } 
/* 57 */     Ac30 ac30 = new Ac30();
/* 58 */     ac30.setAaz308(aaz308_ac30);
/* 59 */     ac30.setAac001(Long.valueOf(this.dtos.getAac001()));
/* 60 */     SysCal syscal = new SysCal();
/* 61 */     ac30.setAae035(syscal.getPyym());
/* 62 */     ac30.setAae160("88");
/* 63 */     ac30.setAae036(HBUtil.getSysdate());
/* 64 */     ac30.setAae011(
/* 65 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 66 */     sess.save(ac30);
/*    */     
/* 68 */     Ac31 ac31 = new Ac31();
/* 69 */     ac31.setAaz308(aaz308_ac30);
/* 70 */     ac31.setAae122("EAC068");
/* 71 */     ac31.setAae123(ac01.getEac068());
/* 72 */     ac31.setAae124(this.dtos.getEac068());
/* 73 */     ac31.setAae121("灞呬繚绫诲瀷");
/* 74 */     ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 75 */     sess.save(ac31);
/* 76 */     ac01.setEac068(this.dtos.getEac068());
/* 77 */     sess.update(ac01);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JblxAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
