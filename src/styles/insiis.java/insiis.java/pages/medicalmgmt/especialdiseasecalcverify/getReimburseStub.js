//ODA Generated JavaScript Stub for EspecialDiseaseCalcVerifyVS.java.getReimburse
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getReimburseStub.js"></script>
function getReimburse(edcdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.edcdto = edcdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasecalcverify/GetReimburseAction.do?method=getReimburse',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

