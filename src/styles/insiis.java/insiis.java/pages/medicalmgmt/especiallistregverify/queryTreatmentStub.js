//ODA Generated JavaScript Stub for EspecialListRegVerifyVS.java.queryTreatment
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryTreatmentStub.js"></script>
function queryTreatment(elrvdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.elrvdto = elrvdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especiallistregverify/QueryTreatmentAction.do?method=queryTreatment',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

