//ODA Generated JavaScript Stub for InsureAlterVS.java.checkinsureterminate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkinsureterminateStub.js"></script>
function checkinsureterminate(aaz001,aaz040,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aaz040 = aaz040;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurealter/CheckinsureterminateAction.do?method=checkinsureterminate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

