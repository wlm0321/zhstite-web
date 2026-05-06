//ODA Generated JavaScript Stub for EgressHospitalCrossProvinceVS.java.checkPatRelReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPatRelRegStub.js"></script>
function checkPatRelReg(chrDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.chrDTO = chrDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egresshospitalcrossprovince/CheckPatRelRegAction.do?method=checkPatRelReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

