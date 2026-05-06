//ODA Generated JavaScript Stub for ChronicDiseaseRegSaveVS.java.getaka120
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getaka120Stub.js"></script>
function getaka120(aka121,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aka121 = aka121;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/chronicdiseaseregsave/Getaka120Action.do?method=getaka120',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

