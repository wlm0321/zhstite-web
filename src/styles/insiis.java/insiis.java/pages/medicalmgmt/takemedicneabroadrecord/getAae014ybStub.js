//ODA Generated JavaScript Stub for EgressHospitalCrossProvinceVS.java.getAae014yb
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae014ybStub.js"></script>
function getAae014yb(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egresshospitalcrossprovince/GetAae014ybAction.do?method=getAae014yb',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

