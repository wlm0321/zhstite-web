/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.ygxzchange.ygxzchangeDTO;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ygxzchangeBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(ygxzchangeDTO dto) throws AppException {
/* 22 */     HBSession sess = HBUtil.getHBSession();
/* 23 */     Query query = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='12'");
/* 24 */     query.setLong("aac001", Long.valueOf(dto.getAac001()).longValue());
/*    */ 
/*    */     
/* 27 */     Query query1 = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='17'");
/* 28 */     query1.setLong("aac001", Long.valueOf(dto.getAac001()).longValue());
/* 29 */     List<Ac20> ac20List1 = query1.list();
/* 30 */     List<Ac20> ac20List = query.list();
/* 31 */     if (ac20List1.size() > 0 && ac20List.size() > 0) {
/* 32 */       Ac20 ac20 = ac20List.get(0);
/* 33 */       ac20.setAac013(dto.getAac013());
/* 34 */       Ac20 ac201 = ac20List1.get(0);
/* 35 */       ac201.setAac013(dto.getAac013());
/* 36 */       sess.update(ac201);
/* 37 */       sess.update(ac20);
/*    */     } else {
/*    */       
/* 40 */       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 41 */       Long aaz157 = Long.valueOf(HBUtil.getSequence("SQ_AAZ157"));
/* 42 */       Ac20DTO ac20dto = new Ac20DTO();
/* 43 */       ac20dto.setAaz159(aaz159);
/* 44 */       ac20dto.setAaz157(aaz157);
/* 45 */       ac20dto.setAaz308(Long.valueOf(0L));
/* 46 */       ac20dto.setEaz132("1");
/* 47 */       ac20dto.setAaz001(Long.valueOf(0L));
/* 48 */       ac20dto.setAac001(Long.valueOf(dto.getAac001()));
/* 49 */       ac20dto.setAae140("12");
/* 50 */       ac20dto.setAaz289(Long.valueOf(0L));
/* 51 */       ac20dto.setAab033("0");
/* 52 */       ac20dto.setAae030(DateUtil.sysDateToNum());
/* 53 */       ac20dto.setAic020(Double.valueOf(0.0D));
/* 54 */       ac20dto.setAac031("4");
/* 55 */       ac20dto.setAac013(dto.getAac013());
/* 56 */       Ac20 ac20 = new Ac20();
/* 57 */       CopyEventBeanExtends.copy(ac20dto, ac20);
/* 58 */       sess.save(ac20);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\ygxzchangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
