//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.getEab001KeyAndValue
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEab001KeyAndValueStub.js"></script>
function getEab001KeyAndValue(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/GetEab001KeyAndValueAction.do?method=getEab001KeyAndValue',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

