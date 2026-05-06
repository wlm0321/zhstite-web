//ODA Generated JavaScript Stub for MedCollectApplyVS.java.getAae140KeyAndValue
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>
function getAae140KeyAndValue(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/medcollectapply/GetAae140KeyAndValueAction.do?method=getAae140KeyAndValue',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

