//ODA Generated JavaScript Stub for fertilityReissueVS.java.getTxxx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTxxxStub.js"></script>
function getTxxx(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/fertilityReissue/GetTxxxAction.do?method=getTxxx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

