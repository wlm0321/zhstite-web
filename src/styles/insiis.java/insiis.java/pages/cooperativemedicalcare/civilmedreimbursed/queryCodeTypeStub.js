//ODA Generated JavaScript Stub for CivilMedReimbursedVS.java.queryCodeType
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryCodeTypeStub.js"></script>
function queryCodeType(eae003,field,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.field = field;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/civilmedreimbursed/QueryCodeTypeAction.do?method=queryCodeType',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

