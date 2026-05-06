//ODA Generated JavaScript Stub for JBNewInsureQueryVS.java.getpeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getpeopleStub.js"></script>
function getpeople(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbnewinsurequery/GetpeopleAction.do?method=getpeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

