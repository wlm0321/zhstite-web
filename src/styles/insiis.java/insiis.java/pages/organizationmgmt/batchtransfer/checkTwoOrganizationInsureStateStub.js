//ODA Generated JavaScript Stub for BatchTransferVS.java.checkTwoOrganizationInsureState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkTwoOrganizationInsureStateStub.js"></script>
function checkTwoOrganizationInsureState(aaz001_from,aaz001_to,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001_from = aaz001_from;
  ODA_TRANSMIT_OBJECT.aaz001_to = aaz001_to;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/batchtransfer/CheckTwoOrganizationInsureStateAction.do?method=checkTwoOrganizationInsureState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

