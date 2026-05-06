//ODA Generated JavaScript Stub for EspecialDiseaseCalcVerifyVS.java.getKfz4
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKfz4Stub.js"></script>
function getKfz4(edcdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.edcdto = edcdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasecalcverify/GetKfz4Action.do?method=getKfz4',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

