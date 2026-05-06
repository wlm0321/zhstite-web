//ODA Generated JavaScript Stub for TreatmentVS.java.queryTreatment
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryTreatmentStub.js"></script>
function queryTreatment(vtdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.vtdto = vtdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/treatment/QueryTreatmentAction.do?method=queryTreatment',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

