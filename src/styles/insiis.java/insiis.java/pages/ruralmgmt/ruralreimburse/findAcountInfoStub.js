//ODA Generated JavaScript Stub for ReiExpVS.java.findAcountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAcountInfoStub.js"></script>
function findAcountInfo(aaz217,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz217 = aaz217;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/FindAcountInfoAction.do?method=findAcountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

