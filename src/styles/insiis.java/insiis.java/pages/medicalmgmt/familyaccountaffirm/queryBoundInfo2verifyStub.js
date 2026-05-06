//ODA Generated JavaScript Stub for FamilyAccountAffirmVS.java.queryBoundInfo2verify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryBoundInfo2verifyStub.js"></script>
function queryBoundInfo2verify(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/familyaccountaffirm/QueryBoundInfo2verifyAction.do?method=queryBoundInfo2verify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

