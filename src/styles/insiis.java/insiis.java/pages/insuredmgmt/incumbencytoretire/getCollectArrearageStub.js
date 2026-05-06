//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.getCollectArrearage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCollectArrearageStub.js"></script>
function getCollectArrearage(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/GetCollectArrearageAction.do?method=getCollectArrearage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

