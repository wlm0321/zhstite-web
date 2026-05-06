//ODA Generated JavaScript Stub for EgressHospitalCrossProvinceVS.java.getKc42
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKc42Stub.js"></script>
function getKc42(prrdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.prrdto = prrdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egresshospitalcrossprovince/GetKc42Action.do?method=getKc42',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

