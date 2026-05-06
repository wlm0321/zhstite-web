//ODA Generated JavaScript Stub for Before200008MedVS.java.getOrg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgStub.js"></script>
function getOrg(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/before200008med/GetOrgAction.do?method=getOrg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

