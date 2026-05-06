//ODA Generated JavaScript Stub for FundCollectAlterVS.java.checkeFundCollectIsAudit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkeFundCollectIsAuditStub.js"></script>
function checkeFundCollectIsAudit(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/fundcollectalter/CheckeFundCollectIsAuditAction.do?method=checkeFundCollectIsAudit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

