//ODA Generated JavaScript Stub for FamilyAccountAffirmVS.java.queryBoundInfo2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryBoundInfo2Stub.js"></script>
function queryBoundInfo2(aac001,aae100,aae016,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae100 = aae100;
  ODA_TRANSMIT_OBJECT.aae016 = aae016;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/familyaccountaffirm/QueryBoundInfo2Action.do?method=queryBoundInfo2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

