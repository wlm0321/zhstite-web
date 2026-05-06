//ODA Generated JavaScript Stub for InsureRegVS.java.getAab454ByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab454ByAaz001Stub.js"></script>
function getAab454ByAaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/GetAab454ByAaz001Action.do?method=getAab454ByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

