//ODA Generated JavaScript Stub for InsureRegVS.java.chkproAab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="chkproAab001Stub.js"></script>
function chkproAab001(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/ChkproAab001Action.do?method=chkproAab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

