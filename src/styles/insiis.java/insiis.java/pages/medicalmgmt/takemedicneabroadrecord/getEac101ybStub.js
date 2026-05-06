//ODA Generated JavaScript Stub for EgressHospitalCrossProvinceVS.java.getEac101yb
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEac101ybStub.js"></script>
function getEac101yb(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egresshospitalcrossprovince/GetEac101ybAction.do?method=getEac101yb',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

