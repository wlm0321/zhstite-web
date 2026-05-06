//ODA Generated JavaScript Stub for QueryFinishInfoVS.java.checkPersonHD
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonHDStub.js"></script>
function checkPersonHD(aac001,hkc001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.hkc001 = hkc001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/queryfinishinfo/CheckPersonHDAction.do?method=checkPersonHD',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

