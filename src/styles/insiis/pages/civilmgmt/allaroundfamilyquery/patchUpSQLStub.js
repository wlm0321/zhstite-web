//ODA Generated JavaScript Stub for AllAroundFamilyQueryVS.java.patchUpSQL
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="patchUpSQLStub.js"></script>
function patchUpSQL(batchAdjustDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.batchAdjustDTO = batchAdjustDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/allaroundfamilyquery/PatchUpSQLAction.do?method=patchUpSQL',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

