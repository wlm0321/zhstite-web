//ODA Generated JavaScript Stub for RemoteFamilyAccountAffirmVS.java.queryBoundInfo1verify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryBoundInfo1verifyStub.js"></script>
function queryBoundInfo1verify(aae135,aac003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/remotefamilyaccountaffirm/QueryBoundInfo1verifyAction.do?method=queryBoundInfo1verify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

