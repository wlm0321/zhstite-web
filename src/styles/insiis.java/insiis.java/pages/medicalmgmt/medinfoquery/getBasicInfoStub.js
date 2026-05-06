//ODA Generated JavaScript Stub for MedInfoQueryVS.java.getBasicInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBasicInfoStub.js"></script>
function getBasicInfo(eac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medinfoquery/GetBasicInfoAction.do?method=getBasicInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

