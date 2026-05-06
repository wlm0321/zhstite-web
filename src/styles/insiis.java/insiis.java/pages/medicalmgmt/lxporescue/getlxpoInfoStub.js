//ODA Generated JavaScript Stub for LxpoRescueVS.java.getlxpoInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getlxpoInfoStub.js"></script>
function getlxpoInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/lxporescue/GetlxpoInfoAction.do?method=getlxpoInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

