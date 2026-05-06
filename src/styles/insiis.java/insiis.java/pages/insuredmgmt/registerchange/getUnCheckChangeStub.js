//ODA Generated JavaScript Stub for RegisterChangeVS.java.getUnCheckChange
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnCheckChangeStub.js"></script>
function getUnCheckChange(aac002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac002 = aac002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/registerchange/GetUnCheckChangeAction.do?method=getUnCheckChange',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

