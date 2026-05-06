//ODA Generated JavaScript Stub for JzgzdqRescueVS.java.getJzgzdqInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getJzgzdqInfoStub.js"></script>
function getJzgzdqInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/jzgzdqrescue/GetJzgzdqInfoAction.do?method=getJzgzdqInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

