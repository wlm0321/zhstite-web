//ODA Generated JavaScript Stub for SpecialCareModifyVS.java.getBasicMess
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBasicMessStub.js"></script>
function getBasicMess(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/specialcaremodify/GetBasicMessAction.do?method=getBasicMess',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

