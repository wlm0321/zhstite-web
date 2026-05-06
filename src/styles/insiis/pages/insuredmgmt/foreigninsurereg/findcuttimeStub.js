//ODA Generated JavaScript Stub for ForeignInsureRegVS.java.findcuttime
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findcuttimeStub.js"></script>
function findcuttime(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/foreigninsurereg/FindcuttimeAction.do?method=findcuttime',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

