//ODA Generated JavaScript Stub for EgressHospitalCrossProvinceVS.java.getAae005dy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae005dyStub.js"></script>
function getAae005dy(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egresshospitalcrossprovince/GetAae005dyAction.do?method=getAae005dy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

