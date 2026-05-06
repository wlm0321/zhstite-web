//ODA Generated JavaScript Stub for InsureRegVS.java.getAab019ByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab019ByAaz001Stub.js"></script>
function getAab019ByAaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/GetAab019ByAaz001Action.do?method=getAab019ByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

