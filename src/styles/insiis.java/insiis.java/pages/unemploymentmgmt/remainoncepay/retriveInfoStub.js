//ODA Generated JavaScript Stub for RemainOncePayVS.java.retriveInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveInfoStub.js"></script>
function retriveInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/remainoncepay/RetriveInfoAction.do?method=retriveInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

