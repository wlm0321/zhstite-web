//ODA Generated JavaScript Stub for GetVaa10VS.java.getVaa10
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getVaa10Stub.js"></script>
function getVaa10(aaa100,aaa102,aaa103,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa100 = aaa100;
  ODA_TRANSMIT_OBJECT.aaa102 = aaa102;
  ODA_TRANSMIT_OBJECT.aaa103 = aaa103;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetVaa10Action.do?method=getVaa10',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

