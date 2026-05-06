package WEB.com.insigma.siis.local.business.fundcollect.bs;

import com.insigma.odin.framework.AppException;
import com.insigma.siis.local.business.fundcollect.bs.Aa51DTO;
import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
import com.insigma.siis.local.business.fundcollect.entity.Ac45;
import java.util.List;
import java.util.Set;

public interface SubsequentCollectionCalculateIntFace {
  Set<String> getNoSubsequentCollectionInsurance() throws AppException;
  
  Long pattern(Long paramLong1, Long paramLong2, Long paramLong3) throws AppException;
  
  Long checkBegin(Long paramLong1, Long paramLong2, String paramString) throws AppException;
  
  void calculate(Ac45DTO paramAc45DTO, Aa51DTO paramAa51DTO, Long paramLong) throws AppException;
  
  List<Ac45> PersonCollectPattern(Ac45 paramAc45) throws AppException;
}


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\SubsequentCollectionCalculateIntFace.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
