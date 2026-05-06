//ODA Generated JavaScript Stub for InsureAlterVS.java.getAb02Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAb02InfoStub.js"></script>
function getAb02Info(aaz001,choose,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.choose = choose;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurealter/GetAb02InfoAction.do?method=getAb02Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

