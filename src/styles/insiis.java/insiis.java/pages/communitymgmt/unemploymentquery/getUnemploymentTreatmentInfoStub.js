//ODA Generated JavaScript Stub for UnemploymentQueryVS.java.getUnemploymentTreatmentInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnemploymentTreatmentInfoStub.js"></script>
function getUnemploymentTreatmentInfo(aac001,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/communitymgmt/unemploymentquery/GetUnemploymentTreatmentInfoAction.do?method=getUnemploymentTreatmentInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

