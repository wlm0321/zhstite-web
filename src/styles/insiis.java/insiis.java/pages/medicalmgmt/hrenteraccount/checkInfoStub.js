//ODA Generated JavaScript Stub for HrEnterAccountVS.java.checkInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInfoStub.js"></script>
function checkInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hrenteraccount/CheckInfoAction.do?method=checkInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

