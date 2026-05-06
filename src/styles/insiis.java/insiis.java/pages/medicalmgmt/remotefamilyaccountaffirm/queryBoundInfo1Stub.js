//ODA Generated JavaScript Stub for RemoteFamilyAccountAffirmVS.java.queryBoundInfo1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryBoundInfo1Stub.js"></script>
function queryBoundInfo1(aae135,aac003,aae100,aae016,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.aae100 = aae100;
  ODA_TRANSMIT_OBJECT.aae016 = aae016;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/remotefamilyaccountaffirm/QueryBoundInfo1Action.do?method=queryBoundInfo1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

