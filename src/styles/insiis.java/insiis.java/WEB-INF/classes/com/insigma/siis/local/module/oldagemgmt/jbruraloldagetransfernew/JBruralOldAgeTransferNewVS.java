/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfernew;
/*    */ 
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfernew.JBruralOldAgeTransferNewDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class JBruralOldAgeTransferNewVS
/*    */   extends VSSupport {
/*    */   public JBruralOldAgeTransferNewDTO seleInfo(Long aac001) {
/* 13 */     JBruralOldAgeTransferNewDTO dto = new JBruralOldAgeTransferNewDTO();
/* 14 */     HBSession sess = HBUtil.getHBSession();
/* 15 */     List<Ac02> li_ac02 = sess.createQuery("from Ac02 where aae140='12' and aac008='1' and aac001=" + aac001).list();
/* 16 */     if (li_ac02.size() <= 0 || li_ac02.isEmpty());
/*    */ 
/*    */     
/* 19 */     dto.setAaz159(((Ac02)li_ac02.get(0)).getAaz159());
/*    */     
/* 21 */     List<Object> aae058 = sess.createSQLQuery("select sum(aae058) from acn1 where (aae101 is null or aae101='0') and aac001=" + 
/* 22 */         aac001).list();
/* 23 */     dto.setAae058(aae058.get(0).toString());
/* 24 */     List<Object> minaae001 = sess.createSQLQuery("select min(aae003) from ac43 where aae140='12' and aae017='0' and aae078='1' and aac001=" + 
/* 25 */         aac001).list();
/* 26 */     dto.setMinaae001(minaae001.get(0).toString());
/* 27 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbruraloldagetransfernew\JBruralOldAgeTransferNewVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
